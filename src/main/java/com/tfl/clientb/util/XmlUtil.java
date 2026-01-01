package com.tfl.clientb.util;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.io.StringWriter;
import java.time.OffsetDateTime;

import com.tfl.clientb.dto.TransactionRequest;

public class XmlUtil {

    public static String convertToXml(
            TransactionRequest req,
            String trxId,
            String bankId) throws Exception {

        TransactionRequestXml xml = new TransactionRequestXml();
        xml.setTrxId(trxId);
        xml.setBankId(bankId);
        xml.setCustomerId(req.getCustomerId());
        xml.setFromAccount(req.getFromAccount());
        xml.setToAccount(req.getToAccount());
        xml.setAmount(req.getAmount());
        xml.setCurrency(req.getCurrency());
        xml.setTimestamp(OffsetDateTime.now());

        JAXBContext context =
                JAXBContext.newInstance(TransactionRequestXml.class);

        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(
                Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(xml, writer);

        return writer.toString();
    }
}
