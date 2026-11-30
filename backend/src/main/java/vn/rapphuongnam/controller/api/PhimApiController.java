package vn.rapphuongnam.controller.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import vn.rapphuongnam.dto.PhimDto;
import vn.rapphuongnam.entity.TrangThaiPhim;
import vn.rapphuongnam.service.PhimService;

//REST API cho trang khach hang (frontend JS), khong tra phim dang An
@RestController
@RequestMapping("/api/phim")
public class PhimApiController {
    private final PhimService phimService;

    public PhimApiController(PhimService phimService) {
        this.phimService = phimService;
    }

    //GET /api/phim?trangThai=dangChieu  hoac  sapChieu
    @GetMapping
    public List<PhimDto> danhSach(@RequestParam(defaultValue = "dangChieu") TrangThaiPhim trangThai) {
        if (trangThai == TrangThaiPhim.an) return List.of();
        return phimService.phimTheoTrangThai(trangThai).stream().map(PhimDto::tu).toList();
    }

    //GET /api/phim/5
    @GetMapping("/{id}")
    public PhimDto chiTiet(@PathVariable Integer id) {
        var p = phimService.layTheoId(id);
        if (p.getTrangThai() == TrangThaiPhim.an) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return PhimDto.tu(p);
    }

    @GetMapping("/tim")
    public List<PhimDto> tim(@RequestParam(defaultValue = "") String tuKhoa) {
        return phimService.timKiem(tuKhoa).stream()
                .filter(p -> p.getTrangThai() != TrangThaiPhim.an)
                .map(PhimDto::tu)
                .toList();
    }
}
