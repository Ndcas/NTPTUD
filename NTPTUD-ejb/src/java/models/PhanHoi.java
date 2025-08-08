package models;

public class PhanHoi {

    private Integer maPhanHoi;

    private String hoTen;

    private String email;

    private String noiDung;

    public PhanHoi() {
    }

    public PhanHoi(Integer maPhanHoi) {
        this.maPhanHoi = maPhanHoi;
    }

    public Integer getMaPhanHoi() {
        return maPhanHoi;
    }

    public void setMaPhanHoi(Integer maPhanHoi) {
        this.maPhanHoi = maPhanHoi;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (maPhanHoi != null ? maPhanHoi.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PhanHoi)) {
            return false;
        }
        PhanHoi other = (PhanHoi) object;
        if ((this.maPhanHoi == null && other.maPhanHoi != null) || (this.maPhanHoi != null && !this.maPhanHoi.equals(other.maPhanHoi))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "models.PhanHoi[ maPhanHoi=" + maPhanHoi + " ]";
    }

}
