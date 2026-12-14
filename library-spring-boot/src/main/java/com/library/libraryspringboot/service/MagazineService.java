package com.library.libraryspringboot.service;

import com.library.libraryspringboot.entity.Magazine;
import com.library.libraryspringboot.vo.ReturnResultVO;

import java.util.List;

/**
 * 期刊业务接口。期刊不支持续借。
 */
public interface MagazineService {
    List<Magazine> list();
    Magazine get(String id);
    Magazine create(Magazine form);
    Magazine borrow(String id);
    ReturnResultVO giveBack(String id);
}
