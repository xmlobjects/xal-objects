/*
 * SPDX-License-Identifier: Apache-2.0
 * Copyright Claus Nagel <claus.nagel@gmail.com>
 */

package org.xmlobjects.xal;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.xmlobjects.XMLObjects;
import org.xmlobjects.stream.XMLReader;
import org.xmlobjects.stream.XMLReaderFactory;
import org.xmlobjects.stream.XMLWriter;
import org.xmlobjects.stream.XMLWriterFactory;
import org.xmlobjects.xal.model.Address;
import org.xmlobjects.xal.util.XALConstants;

import java.io.StringReader;
import java.io.StringWriter;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class XAL20RoundTripTest {
    private static XMLObjects xmlObjects;

    @BeforeAll
    static void setup() throws Exception {
        xmlObjects = XMLObjects.newInstance();
    }

    private static Address read(String xml) throws Exception {
        try (XMLReader reader = XMLReaderFactory.newInstance(xmlObjects).createReader(new StringReader(xml))) {
            return xmlObjects.fromXML(reader, Address.class);
        }
    }

    private static String write(Address address) throws Exception {
        return write(address, XALConstants.XAL_2_0_NAMESPACE);
    }

    private static String write(Address address, String namespace) throws Exception {
        StringWriter out = new StringWriter();
        try (XMLWriter writer = XMLWriterFactory.newInstance(xmlObjects).createWriter(out)) {
            xmlObjects.toXML(writer, address, namespace);
        }

        return out.toString();
    }

    @Test
    void validFromAndValidToDate() throws Exception {
        Address address = read("<AddressDetails xmlns=\"" + XALConstants.XAL_2_0_NAMESPACE + "\""
                + " ValidFromDate=\"2020-01-01T00:00:00Z\" ValidToDate=\"2025-01-01T00:00:00Z\"/>");

        assertEquals(OffsetDateTime.of(2020, 1, 1, 0, 0, 0, 0, ZoneOffset.UTC), address.getDateValidFrom());
        assertEquals(OffsetDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZoneOffset.UTC), address.getDateValidTo());

        String xml = write(address);
        assertTrue(xml.contains("ValidFromDate=\"2020-01-01T00:00:00Z\""), xml);
        assertTrue(xml.contains("ValidToDate=\"2025-01-01T00:00:00Z\""), xml);
    }

    @Test
    void typeOfDependentThoroughfare() throws Exception {
        Address address = read("<AddressDetails xmlns=\"" + XALConstants.XAL_2_0_NAMESPACE + "\"><Country><Locality>"
                + "<Thoroughfare Type=\"Road\"><ThoroughfareName>Main</ThoroughfareName>"
                + "<DependentThoroughfare Type=\"Street\"><ThoroughfareName>Side</ThoroughfareName></DependentThoroughfare>"
                + "</Thoroughfare></Locality></Country></AddressDetails>");

        String xml = write(address);
        assertTrue(xml.matches("(?s).*<([A-Za-z0-9]+:)?Thoroughfare Type=\"Road\".*"), xml);
        assertTrue(xml.matches("(?s).*<([A-Za-z0-9]+:)?DependentThoroughfare Type=\"Street\".*"), xml);
    }

    @Test
    void otherAttributesAreKept() throws Exception {
        Address address = read("<AddressDetails xmlns=\"" + XALConstants.XAL_2_0_NAMESPACE + "\""
                + " xmlns:x=\"urn:example\" x:a=\"1\" x:b=\"2\"/>");

        assertEquals("1", address.getOtherAttributes().getValue("urn:example", "a"));
        assertEquals("2", address.getOtherAttributes().getValue("urn:example", "b"));
    }

    private static String addressDetails(String content) {
        return "<AddressDetails xmlns=\"" + XALConstants.XAL_2_0_NAMESPACE + "\">" + content + "</AddressDetails>";
    }

    private static int count(String xml, String element) {
        return xml.split("<([A-Za-z0-9]+:)?" + element + "[ />]", -1).length - 1;
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "<Locality>%s</Locality>",
            "<Locality><DependentLocality>%s</DependentLocality></Locality>",
            "<AdministrativeArea>%s</AdministrativeArea>",
            "<AdministrativeArea><SubAdministrativeArea>%s</SubAdministrativeArea></AdministrativeArea>"
    })
    void emptyPostOfficeIsOnlyWrittenToXAL20(String parent) throws Exception {
        Address address = read(addressDetails(parent.formatted("<PostOffice Type=\"branch\"/>")));
        assertNull(address.getPostOffice());
        assertEquals(0, count(write(address, XALConstants.XAL_3_0_NAMESPACE), "PostOffice"));
        assertEquals(1, count(write(address), "PostOffice"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "<Locality>%s</Locality>",
            "<Locality><DependentLocality>%s</DependentLocality></Locality>",
            "<Locality><PostOffice>%s</PostOffice></Locality>",
            "<Locality><PostBox><PostBoxNumber>1</PostBoxNumber>%s</PostBox></Locality>",
            "<Locality><Thoroughfare>%s</Thoroughfare></Locality>",
            "<Locality><Premise>%s</Premise></Locality>",
            "<Locality><Premise><SubPremise>%s</SubPremise></Premise></Locality>",
            "<AdministrativeArea>%s</AdministrativeArea>",
            "<AdministrativeArea><SubAdministrativeArea>%s</SubAdministrativeArea></AdministrativeArea>"
    })
    void emptyPostalCodeIsOnlyWrittenToXAL20(String parent) throws Exception {
        Address address = read(addressDetails(parent.formatted("<PostalCode/>")));
        assertNull(address.getPostCode());
        assertEquals(0, count(write(address, XALConstants.XAL_3_0_NAMESPACE), "PostCode"));
        assertEquals(1, count(write(address), "PostalCode"));
    }

    @Test
    void contentOfPostOfficeWithoutNameIsKept() throws Exception {
        Address address = read(addressDetails("<Locality><PostOffice>"
                + "<PostBox><PostBoxNumber>1</PostBoxNumber></PostBox>"
                + "<PostalCode><PostalCodeNumber>2</PostalCodeNumber></PostalCode></PostOffice></Locality>"));

        String xml = write(address, XALConstants.XAL_3_0_NAMESPACE);
        assertEquals(0, count(xml, "PostOffice"), xml);
        assertEquals(1, count(xml, "PostalDeliveryPoint"), xml);
        assertEquals(1, count(xml, "PostCode"), xml);

        xml = write(address);
        assertEquals(1, count(xml, "PostBoxNumber"), xml);
        assertEquals(1, count(xml, "PostalCodeNumber"), xml);
    }

    @Test
    void namedPostOfficeAfterEmptyPostOfficeIsKept() throws Exception {
        Address address = read(addressDetails("<Locality><PostOffice/><DependentLocality>"
                + "<PostOffice><PostOfficeName>Main</PostOfficeName></PostOffice></DependentLocality></Locality>"));

        for (String namespace : List.of(XALConstants.XAL_2_0_NAMESPACE, XALConstants.XAL_3_0_NAMESPACE)) {
            String xml = write(address, namespace);
            assertTrue(xml.contains(">Main<"), xml);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "<Locality>%s</Locality>",
            "<Locality><DependentLocality>%s</DependentLocality></Locality>",
            "<AdministrativeArea>%s</AdministrativeArea>"
    })
    void nameOfPostOfficeWithPostBoxIsKept(String parent) throws Exception {
        Address address = read(addressDetails(parent.formatted("<PostOffice><PostOfficeName>Main</PostOfficeName>"
                + "<PostBox><PostBoxNumber>1</PostBoxNumber></PostBox></PostOffice>")));

        String xml = write(address);
        assertEquals(1, count(xml, "PostBox"), xml);
        assertTrue(xml.matches("(?s).*PostOfficeName>Main</.*<([A-Za-z0-9]+:)?PostBox>.*</([A-Za-z0-9]+:)?PostOffice>.*"), xml);
    }
}
