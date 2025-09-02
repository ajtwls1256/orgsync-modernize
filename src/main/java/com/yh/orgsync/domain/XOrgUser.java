package com.yh.orgsync.domain;

public class XOrgUser {
    private String empNo;
    private String name;
    private String deptCode;
    private boolean active;

    public XOrgUser() {}

    public XOrgUser(String empNo, String name, String deptCode, boolean active) {
        this.empNo = empNo;
        this.name = name;
        this.deptCode = deptCode;
        this.active = active;
    }

    public String getEmpNo() {
        return empNo;
    }
    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDeptCode() {
        return deptCode;
    }
    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof XOrgUser)) return false;
        XOrgUser that = (XOrgUser) o;
        if (empNo == null) return that.empNo == null;
        return empNo.equals(that.empNo);
    }

    @Override
    public int hashCode() {
        return empNo == null ? 0 : empNo.hashCode();
    }

    @Override
    public String toString() {
        return "XOrgUser{" +
                "empNo='" + empNo + '\'' +
                ", name='" + name + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", active=" + active +
                '}';
    }
}
