package com.tfl.clientb.util;

import jakarta.xml.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@XmlRootElement(name = "TransactionRequest")
@XmlAccessorType(XmlAccessType.FIELD)
public class TransactionRequestXml {

    @XmlElement(name = "TrxId")
    private String trxId;

    @XmlElement(name = "BankId")
    private String bankId;

    @XmlElement(name = "CustomerId")
    private Long customerId;

    @XmlElement(name = "FromAccount")
    private String fromAccount;

    @XmlElement(name = "ToAccount")
    private String toAccount;

    @XmlElement(name = "Amount")
    private BigDecimal amount;

    @XmlElement(name = "Currency")
    private String currency;

    @XmlElement(name = "Timestamp")
    private OffsetDateTime timestamp;

    public String getTrxId() { return trxId; }
    public void setTrxId(String trxId) { this.trxId = trxId; }

    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getFromAccount() { return fromAccount; }
    public void setFromAccount(String fromAccount) { this.fromAccount = fromAccount; }

    public String getToAccount() { return toAccount; }
    public void setToAccount(String toAccount) { this.toAccount = toAccount; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public OffsetDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
}

