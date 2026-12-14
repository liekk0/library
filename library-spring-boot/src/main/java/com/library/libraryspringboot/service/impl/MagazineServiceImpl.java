package com.library.libraryspringboot.service.impl;

import com.library.libraryspringboot.entity.ItemStatus;
import com.library.libraryspringboot.entity.Magazine;
import com.library.libraryspringboot.error.NotFoundException;
import com.library.libraryspringboot.mapper.MagazineMapper;
import com.library.libraryspringboot.service.MagazineService;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MagazineServiceImpl implements MagazineService {

    private final MagazineMapper magazineMapper;

    public MagazineServiceImpl(MagazineMapper magazineMapper) {
        this.magazineMapper = magazineMapper;
    }

    @Override
    public List<Magazine> list() {
        return magazineMapper.findAll();
    }

    @Override
    public Magazine get(String id) {
        Magazine magazine = magazineMapper.findById(id);
        if (magazine == null) throw new NotFoundException("期刊不存在: " + id);
        return magazine;
    }

    @Override
    public Magazine create(Magazine form) {
        String title = form.getTitle();
        String issue = form.getIssue();
        if (title == null || title.isBlank()) throw new IllegalArgumentException("期刊名不能为空");
        if (issue == null || issue.isBlank()) throw new IllegalArgumentException("期号不能为空");
        form.setId(magazineMapper.nextId());
        form.setTitle(title.trim());
        form.setIssue(issue.trim());
        form.setStatus(ItemStatus.AVAILABLE);
        magazineMapper.insert(form);
        return form;
    }

    @Override
    public Magazine borrow(String id) {
        Magazine magazine = get(id);
        magazine.borrow(LocalDate.now());
        magazineMapper.update(magazine);
        return magazine;
    }

    @Override
    public ReturnResultVO giveBack(String id) {
        Magazine magazine = get(id);
        LocalDate today = LocalDate.now();
        long overdueDays = magazine.getOverdueDays(today);
        double fine = magazine.giveBack(today);
        magazineMapper.update(magazine);
        return new ReturnResultVO(magazine.getId(), magazine.getTitle(), overdueDays, fine);
    }
}
