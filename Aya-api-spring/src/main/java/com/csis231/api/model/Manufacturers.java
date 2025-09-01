package com.csis231.api.model;

import jakarta.persistence.*;

@Entity
public class Manufacturers {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "manufacturers_ID", nullable = false)
    private Integer manufacturersId;
    @Basic
    @Column(name = "MName", nullable = false, length = 255)
    private String mName;

    public Integer getManufacturersId() {
        return manufacturersId;
    }

    public void setManufacturersId(Integer manufacturersId) {
        this.manufacturersId = manufacturersId;
    }

    public String getmName() {
        return mName;
    }

    public void setmName(String mName) {
        this.mName = mName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Manufacturers that = (Manufacturers) o;

        if (manufacturersId != null ? !manufacturersId.equals(that.manufacturersId) : that.manufacturersId != null)
            return false;
        if (mName != null ? !mName.equals(that.mName) : that.mName != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = manufacturersId != null ? manufacturersId.hashCode() : 0;
        result = 31 * result + (mName != null ? mName.hashCode() : 0);
        return result;
    }
}
