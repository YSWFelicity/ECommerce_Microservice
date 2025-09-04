package com.atguigu.spzx.log.enums;

import lombok.Getter;

@Getter
public enum BusinessTypeEnum {
    SELECT(0),
    INSERT(1),
    DELETE(2),
    UPDATE(3);
    private int type;
    private BusinessTypeEnum(int type){
        this.type = type;
    }
}
