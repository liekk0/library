package com.library.libraryspringboot.service;

import com.library.libraryspringboot.entity.Dvd;
import com.library.libraryspringboot.vo.ReturnResultVO;

import java.util.List;

/**
 * 光盘业务接口。光盘不支持续借。
 */
public interface DvdService {
    List<Dvd> list();
    Dvd get(String id);
    Dvd create(Dvd form);
    Dvd borrow(String id);
    ReturnResultVO giveBack(String id);
}
