create database QuanLyHieuSach
use QuanLyHieuSach
drop database QuanLyHieuSach

use QUANLYBANHANG


set dateformat dmy

select * from NHANVIEN
select * from KHACHHANG
select * from SACH
select * from CHITIETHOADON

create table SACH
( 
	MaSach INT NOT NULL IDENTITY(1,1),
	TenSach nvarchar(50) not null,
	TenTacGia nvarchar(50) not null,
	TenNXB nvarchar(50) not null,
	TenTheLoai nvarchar(20) not null,
	NamXuatBan int,
	DonGiaBan float not null,
	TonKho int not null
	constraint pk_sach primary key(MaSach)
)

CREATE TABLE KHACHHANG
(
	MaKH	INT NOT NULL IDENTITY(1,1),	
	HoTen	nvarchar(40) not null,
	DiaChi nvarchar(50),
	SDT	varchar(20),
	NgDK	smalldatetime not null
	constraint pk_kh primary key(MaKH)
)

CREATE TABLE NHANVIEN
(
	MaNV	INT NOT NULL IDENTITY(1,1),	
	HoTen	nvarchar(40) not null,
	TenChucVu varchar(10) not null,
	SDT	varchar(20) not null,
	NgVL smalldatetime not null,
	SoNgayLam int,
	HeSoTN float,
	LuongCoBan float not null,
	LuongHangThang float,
	constraint pk_nv primary key(MANV)
)

create table HOADON
(
	MaHD	INT NOT NULL IDENTITY(1,1),	
	MaNV	INT NOT NULL,
	MaKH	INT not null,
	TriGia float not null,
	NgLapHD	smalldatetime,
	constraint pk_HOADON primary key(MaHD)
)


CREATE TABLE CHITIETHOADON
(
	MaCTHD INT NOT NULL IDENTITY(1,1),
	MaHD	INT not null,
	MaSach  INT not null,
	SoLuong	int not null,
	constraint pk_CTHD primary key(MaCTHD)
)

CREATE TABLE TAIKHOAN
(
	TaiKhoan varchar(30) not null,
	MatKhau varchar(30) not null,	
	MaNV char(5),
	Quyen varchar(10) not null,
	constraint pk_TK primary key(TaiKhoan)
)

ALTER TABLE HOADON ADD CONSTRAINT fk01_HD FOREIGN KEY(maNV) REFERENCES NHANVIEN(MaNV)
ALTER TABLE HOADON ADD CONSTRAINT fk02_HD FOREIGN KEY(MAKH) REFERENCES KHACHHANG(MAKH)

ALTER TABLE CHITIETHOADON ADD CONSTRAINT fk01_CTHD FOREIGN KEY(MaHD) REFERENCES HOADON(MaHD)
ALTER TABLE CHITIETHOADON ADD CONSTRAINT fk02_CTHD FOREIGN KEY(MaSach) REFERENCES Sach(MaSach)

-- Thêm dữ liệu
-- KHACHHANG
insert into khachhang values(N'Nguyễn Văn A',N'731 Trần Hưng Đạo, Q5, TpHCM','08823451','22/07/2022')
insert into khachhang values(N'Trần Ngọc Hân',N'23/5 Nguyễn Trãi, Q5, TpHCM','0908256478','30/07/2022')
insert into khachhang values(N'Trần Ngọc Linh',N'45 Nguyễn Cảnh Chan, Q1, TpHCM','0938776266','08/08/2023')
insert into khachhang values(N'Tran Minh Long',N'50/34 Lê Đại Hành, Q10, TpHCM','0917325476','10/02/2022')
insert into khachhang values(N'Lê Nhật Minh',N'34 Trương Định, Q3, TpHCM','08246108','28/10/2023')
insert into khachhang values(N'Lê Hoài Thương',N'227 Nguyễn Văn Cừ, Q5, TpHCM','08631738','24/11/2023')
insert into khachhang values(N'Nguyễn Văn Tâm',N'32/3 Trần Bình Trọng, Q5, TpHCM','0916783565','12/01/2022')
insert into khachhang values(N'Phan Thị Thanh',N'45/2 An Dương Vương, Q5, TpHCM','0938435756','13/12/2022')
insert into khachhang values(N'Lê Hà Vinh',N'873 Lê Hồng Phong, Q5, TpHCM','08654763','14/01/2023')
insert into khachhang values(N'Hà Duy Lập',N'34/34B Nguyễn Trãi, Q1, TpHCM','08768904','16/01/2022')
insert into khachhang values(N'Hà Duy Lập',N'34/34B Nguyễn Trãi, Q1, TpHCM','08768904','16/01/2022')

--NHANVIEN
insert into nhanvien values( N'Nguyễn Thị Thu Thủy','Kho','0927345678','13/04/2020',25, 0.2, 3000000,null)
insert into nhanvien values( N'Lê Thị Hương Yến','BanHang','0987567390','21/04/2020', 26, null, 4000000, null)
insert into nhanvien values( N'Trần Nhựt Phát','Kho','0997047382','27/04/2020',15, 0.1, 2500000, null)
insert into nhanvien values( N'Ngô Thanh Tuấn','Kho','0913758498','24/06/2020', 30, 0.3, 3500000, null)
insert into nhanvien values( N'Phạm Ngọc Quí','BanHang','0918590387','20/07/2020', 20, null, 3000000, null)
insert into nhanvien values( N'Nguyễn Võ Hoàng Huy','BanHang','0918590387','20/07/2020', '30', null, 3000000, null)

--TAIKHOAN
insert into taikhoan values('kho','12345', 1,'Kho')
insert into taikhoan values('banhang','12345', 2,'BanHang')
insert into taikhoan values('admin','12345',null,'Admin')

-- Sach
insert into sach values( N'Thế Giới Như Tôi Thấy', N'Albert Einstein', N'NXB Tri Thức', 'KhoaHoc', 2020, 100000, 100)
insert into sach values( N'Lồng Kính - Tự Động Hóa Và Chúng Ta', N'Nicholas Carr', N'NXB Trẻ', 'KhoaHoc', 2020, 90000, 100)
insert into sach values( N'Chiếc Xe Kéo Ma', N'Rudyard Kipling', N'NXB Văn Học', 'KinhDi', 2018, 67000, 100)
insert into sach values( N'Tết Ở Làng Địa Ngục', N'Thảo Trang', N'NXB Thanh Niên', 'KinhDi', 2015, 169000, 100)
insert into sach values( N'Nghệ Thuật Thuyết Phục Đỉnh Cao', N'Peter Coughter', N'NXB Lao Động Xã Hội', 'KinhTe', 2019, 67000, 100)
insert into sach values( N'Tiktok Marketing', N'Markus Rach', N'NXB Thanh Niên', 'KinhTe', 2022, 139000, 100)
insert into sach values( N'Đế Chế Atlantis Và Những Vương Quốc Biến Mất', N'Frank Joseph',  N'NXB Dân Trí', 'LichSu', 2005, 165000, 100)
insert into sach values( N'Theo Dấu Chân Bác Hồ (Tái Bản 2023)', N'Phan Văn Hoàng', N'NXB Tổng Hợp TPHCM', 'LichSu', 2010, 65000, 100)
insert into sach values( N'Khoa học về nấu ăn: The science of cooking', N'Stuart Farrimond', N'NXB Thế Giới', 'NauAn', 2018, 280000, 100)
insert into sach values( N'Việt Nam Miền Ngon', N'Lê Rin', N'NXB Lao Động Xã Hội', 'NauAn', 2020, 155000, 100)
insert into sach values( N'Anh Chàng Ngu Ngơ Và Cô Nàng Rắc Rối',N'Caprice Crain', N'NXB Thời Đại', 'NgonTinh', 2022, 99000, 100)
insert into sach values( N'Một Đời Một Kiếp, Giang Nam Lão',N'Mặc Bảo Phi Bảo', N'NXB Dân Trí', 'NgonTinh', 2015, 110000, 100)
insert into sach values( N'Ánh sáng vô hình',N'Anthony Doerr', N'NXB Văn Học', 'SachHoc', 2018, 119000, 100)
insert into sach values( N'Ba Người Khác' , N'Tô Hoài', N'NXB Đà Nẵng', 'SachHoc', 2006, 85000, 100)
insert into sach values( N'Làm Sạch Mạch Và Máu (Tái Bản)', N'Nishi Katsuzo', N'NXB Lao Động', 'YHoc', 2003, 63000, 100)
insert into sach values( N'Ung thư không phải là bệnh (Tái bản)', N'Andreas Moritz', N'NXB Thế Giới', 'YHoc', 2005, 133000, 100)

