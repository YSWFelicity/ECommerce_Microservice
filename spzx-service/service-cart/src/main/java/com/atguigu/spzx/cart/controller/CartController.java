package com.atguigu.spzx.cart.controller;

import com.atguigu.spzx.cart.service.CartService;
import com.atguigu.spzx.model.entity.cart.CartItem;
import com.atguigu.spzx.model.vo.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "购物车模块")
@RequestMapping("/api/order/cart")
public class CartController {
    @Resource
    CartService cartService;
    // @Operation(summary = "查询购物车")
    // @GetMapping("/auth/cartList")
    // public Result cartList(){
    //     List<CartItem> cartItemList =  cartService.cartList();
    //     return Result.ok().data(cartItemList);
    // }

    @Operation(summary = "添加商品到购物车接口")
    @GetMapping("/auth/addToCart/{skuId}/{skuNum}")
    public Result addToCart(@PathVariable("skuId")Long skuId,
                            @PathVariable("skuNum")Integer skuNum){
        cartService.addToCart(skuId, skuNum);
        return Result.ok();
    }
}
