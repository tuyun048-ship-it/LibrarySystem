package com.library.entity;

import lombok.Data;

@Data
public class Reader {
    private Integer readId;
    private String readName;
    private String phone;
    private String readerNo;   // 借阅证号
    private Integer status;    // 1-正常 0-停用

    public Reader(){

    }

    public Reader(Integer readId, String readName, String phone, String readerNo, Integer status) {
        this.readId = readId;
        this.readName = readName;
        this.phone = phone;
        this.readerNo = readerNo;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reade{" +
                "readId=" + readId +
                ", readName='" + readName + '\'' +
                ", phone='" + phone + '\'' +
                ", readerNo='" + readerNo + '\'' +
                ", status=" + status +
                '}';
    }

    public Integer getReadId() {
        return readId;
    }

    public void setReadId(Integer readId) {
        this.readId = readId;
    }

    public String getReadName() {
        return readName;
    }

    public void setReadName(String readName) {
        this.readName = readName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getReaderNo() {
        return readerNo;
    }

    public void setReaderNo(String readerNo) {
        this.readerNo = readerNo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
