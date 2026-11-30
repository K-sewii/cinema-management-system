package vn.rapphuongnam.entity;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

//Bang Phim, lien ket n-n voi TheLoai qua bang PhimTheLoai
@Entity
@Table(name = "Phim")
public class Phim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "tenPhim", nullable = false, length = 200)
    private String tenPhim;

    @Column(name = "daoDien", length = 100)
    private String daoDien;

    @Column(name = "dienVien", length = 255)
    private String dienVien;

    @Column(name = "thoiLuong", nullable = false)
    private int thoiLuong;

    @Column(name = "ngonNgu", length = 50)
    private String ngonNgu;

    @Column(name = "phuDe", length = 50)
    private String phuDe;

    @Column(name = "ngayKhoiChieu", nullable = false)
    private LocalDate ngayKhoiChieu;

    @Column(name = "ngayKetThuc", nullable = false)
    private LocalDate ngayKetThuc;

    @Column(name = "doTuoi", nullable = false, length = 3)
    private String doTuoi;

    @Column(name = "moTa")
    private String moTa;

    @Column(name = "poster", length = 255)
    private String poster;

    @Column(name = "trailer", length = 255)
    private String trailer;

    @Column(name = "trangThai", nullable = false, length = 10)
    private String trangThai = "sapChieu";

    //Danh sach the loai it nen lay luon (EAGER) cho de hien thi
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "PhimTheLoai",
            joinColumns = @JoinColumn(name = "phimId"),
            inverseJoinColumns = @JoinColumn(name = "theLoaiId"))
    private Set<TheLoai> theLoai = new LinkedHashSet<>();

    //Chuoi the loai de hien thi: "Hành động, Hài"
    public String getTenCacTheLoai() {
        return theLoai.stream()
                .sorted(Comparator.comparing(TheLoai::getId))
                .map(TheLoai::getTenTheLoai)
                .collect(Collectors.joining(", "));
    }

    public String getMaPhim() {
        return id == 0 ? "" : String.format("P%04d", id);
    }

    //Kiem tra truong bat buoc, thoi luong lon hon 0, ngay ket thuc khong truoc ngay khoi chieu
    public boolean kiemTraHopLe() {
        if (tenPhim == null || tenPhim.isBlank()) return false;
         if (thoiLuong <= 0) return false;
        if (ngayKhoiChieu == null || ngayKetThuc == null) return false;
        if (ngayKetThuc.isBefore(ngayKhoiChieu)) return false;
        if (doTuoi == null || theLoai == null || theLoai.isEmpty()) return false;
        return true;
    }

    //Chuyen trang thai phim (sapChieu, dangChieu, an); tra ve false neu gia tri khong hop le hoac khong doi
    public boolean doiTrangThai(String trangThai) {
        if (trangThai == null || trangThai.equals(this.trangThai)) return false;
        if (!trangThai.equals("sapChieu") && !trangThai.equals("dangChieu") && !trangThai.equals("an")) return false;
        this.trangThai = trangThai;
        return true;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id == null ? 0 : id; }
    public String getTenPhim() { return tenPhim; }
    public void setTenPhim(String tenPhim) { this.tenPhim = tenPhim; }
    public String getDaoDien() { return daoDien; }
    public void setDaoDien(String daoDien) { this.daoDien = daoDien; }
    public String getDienVien() { return dienVien; }
    public void setDienVien(String dienVien) { this.dienVien = dienVien; }
    public Integer getThoiLuong() { return thoiLuong; }
    public void setThoiLuong(Integer thoiLuong) { this.thoiLuong = thoiLuong == null ? 0 : thoiLuong; }
    public String getNgonNgu() { return ngonNgu; }
    public void setNgonNgu(String ngonNgu) { this.ngonNgu = ngonNgu; }
    public String getPhuDe() { return phuDe; }
    public void setPhuDe(String phuDe) { this.phuDe = phuDe; }
    public LocalDate getNgayKhoiChieu() { return ngayKhoiChieu; }
    public void setNgayKhoiChieu(LocalDate ngayKhoiChieu) { this.ngayKhoiChieu = ngayKhoiChieu; }
    public LocalDate getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(LocalDate ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }
    //Thuoc tinh luu String (P, C13, C16, C18), doi sang enum DoTuoi khi dung
    public DoTuoi getDoTuoi() { return doTuoi == null ? null : DoTuoi.valueOf(doTuoi); }
    public void setDoTuoi(DoTuoi doTuoi) { this.doTuoi = doTuoi == null ? null : doTuoi.name(); }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    public String getTrailer() { return trailer; }
    public void setTrailer(String trailer) { this.trailer = trailer; }
    //Thuoc tinh luu String (sapChieu, dangChieu, an), doi sang enum TrangThaiPhim khi dung
    public TrangThaiPhim getTrangThai() { return trangThai == null ? null : TrangThaiPhim.valueOf(trangThai); }
    public void setTrangThai(TrangThaiPhim trangThai) { this.trangThai = trangThai == null ? null : trangThai.name(); }
    public Set<TheLoai> getTheLoai() { return theLoai; }
    public void setTheLoai(Set<TheLoai> theLoai) { this.theLoai = theLoai; }
}
