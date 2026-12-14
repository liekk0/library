package com.library.libraryspringboot.controller;

import com.library.libraryspringboot.common.Result;
import com.library.libraryspringboot.entity.Magazine;
import com.library.libraryspringboot.service.MagazineService;
import com.library.libraryspringboot.vo.MagazineVO;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/magazines")
public class MagazineController {

    private final MagazineService magazineService;

    public MagazineController(MagazineService magazineService) {
        this.magazineService = magazineService;
    }

    @GetMapping
    public Result<List<MagazineVO>> list() {
        return Result.success(magazineService.list().stream().map(MagazineVO::from).toList());
    }

    @GetMapping("/{id}")
    public Result<MagazineVO> get(@PathVariable String id) {
        return Result.success(MagazineVO.from(magazineService.get(id)));
    }

    @PostMapping
    public Result<MagazineVO> create(@RequestBody Magazine magazine) {
        return Result.success(MagazineVO.from(magazineService.create(magazine)));
    }

    @PostMapping("/{id}/borrow")
    public Result<MagazineVO> borrow(@PathVariable String id) {
        return Result.success(MagazineVO.from(magazineService.borrow(id)));
    }

    @PostMapping("/{id}/return")
    public Result<ReturnResultVO> giveBack(@PathVariable String id) {
        return Result.success(magazineService.giveBack(id));
    }
}
