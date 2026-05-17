package re.cntt1.ptit_cntt1_it211_session03_bai4.controller;

import re.cntt1.ptit_cntt1_it211_session03_bai4.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public List<SinhVien> getDanhSachSinhVien() {

        List<SinhVien> danhSach = new ArrayList<>();

        danhSach.add(
                new SinhVien(
                        "SV001",
                        "Nguyen Van A",
                        8.5
                )
        );

        danhSach.add(
                new SinhVien(
                        "SV002",
                        "Tran Thi B",
                        7.8
                )
        );

        danhSach.add(
                new SinhVien(
                        "SV003",
                        "Le Van C",
                        9.1
                )
        );

        return danhSach;
    }
}
