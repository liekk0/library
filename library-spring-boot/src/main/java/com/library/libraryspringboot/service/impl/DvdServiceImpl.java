package com.library.libraryspringboot.service.impl;

import com.library.libraryspringboot.entity.Dvd;
import com.library.libraryspringboot.entity.ItemStatus;
import com.library.libraryspringboot.error.NotFoundException;
import com.library.libraryspringboot.mapper.DvdMapper;
import com.library.libraryspringboot.service.DvdService;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DvdServiceImpl implements DvdService {

    private final DvdMapper dvdMapper;

    public DvdServiceImpl(DvdMapper dvdMapper) {
        this.dvdMapper = dvdMapper;
    }

    @Override
    public List<Dvd> list() {
        return dvdMapper.findAll();
    }

    @Override
    public Dvd get(String id) {
        Dvd dvd = dvdMapper.findById(id);
        if (dvd == null) throw new NotFoundException("光盘不存在: " + id);
        return dvd;
    }

    @Override
    public Dvd create(Dvd form) {
        String title = form.getTitle();
        if (title == null || title.isBlank()) throw new IllegalArgumentException("光盘名不能为空");
        if (form.getMinutes() <= 0) throw new IllegalArgumentException("时长必须大于0");
        form.setId(dvdMapper.nextId());
        form.setTitle(title.trim());
        form.setStatus(ItemStatus.AVAILABLE);
        dvdMapper.insert(form);
        return form;
    }

    @Override
    public Dvd borrow(String id) {
        Dvd dvd = get(id);
        dvd.borrow(LocalDate.now());
        dvdMapper.update(dvd);
        return dvd;
    }

    @Override
    public ReturnResultVO giveBack(String id) {
        Dvd dvd = get(id);
        LocalDate today = LocalDate.now();
        long overdueDays = dvd.getOverdueDays(today);
        double fine = dvd.giveBack(today);
        dvdMapper.update(dvd);
        return new ReturnResultVO(dvd.getId(), dvd.getTitle(), overdueDays, fine);
    }
}
