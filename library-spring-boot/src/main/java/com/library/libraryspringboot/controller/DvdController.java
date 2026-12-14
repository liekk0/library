package com.library.libraryspringboot.controller;

import com.library.libraryspringboot.common.Result;
import com.library.libraryspringboot.entity.Dvd;
import com.library.libraryspringboot.service.DvdService;
import com.library.libraryspringboot.vo.DvdVO;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dvds")
public class DvdController {

    private final DvdService dvdService;

    public DvdController(DvdService dvdService) {
        this.dvdService = dvdService;
    }

    @GetMapping
    public Result<List<DvdVO>> list() {
        return Result.success(dvdService.list().stream().map(DvdVO::from).toList());
    }

    @GetMapping("/{id}")
    public Result<DvdVO> get(@PathVariable String id) {
        return Result.success(DvdVO.from(dvdService.get(id)));
    }

    @PostMapping
    public Result<DvdVO> create(@RequestBody Dvd dvd) {
        return Result.success(DvdVO.from(dvdService.create(dvd)));
    }

    @PostMapping("/{id}/borrow")
    public Result<DvdVO> borrow(@PathVariable String id) {
        return Result.success(DvdVO.from(dvdService.borrow(id)));
    }

    @PostMapping("/{id}/return")
    public Result<ReturnResultVO> giveBack(@PathVariable String id) {
        return Result.success(dvdService.giveBack(id));
    }
}
