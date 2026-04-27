package com.restaurant.exercise_01.model;

public class RestaurantProfile {
    private String name;
    private String phone;
    private boolean active;

    public RestaurantProfile(String name, String phone, boolean active) {
        this.name = name;
        this.phone = phone;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

/*
1. Tại sao "Tên cửa hàng" lại bị null?
Cơ chế Data Binding của Spring tự động ánh xạ (map) dữ liệu từ request vào đối tượng Java (POJO) bằng cách đối chiếu giá trị của thuộc tính name trên thẻ HTML với tên biến (field name) trong class Model.

Trong file HTML, thẻ input được đặt là name="restaurantName".

Trong class RestaurantProfile, thuộc tính lại được khai báo là private String name;.
Vì hai tên này không khớp nhau, Spring không thể gọi hàm setName() để gán dữ liệu. Do đó, trường name bị bỏ qua và mang giá trị mặc định của Object là null.

2. Tại sao ô checkbox trạng thái active kiểu boolean không hoạt động đúng?
Trong class Model, biến active được khai báo kiểu nguyên thủy boolean.
Khi Spring nhận dữ liệu từ form submit, bộ chuyển đổi kiểu (Type Converter) mặc định của nó chỉ có thể ép kiểu (parse) các giá trị như "true", "on", "yes", hoặc "1" thành giá trị true của boolean.
Ở form hiện tại, Fresher đã gán value="MỞ_CỬA". Khi tick chọn và submit, Spring nhận được chuỗi "MỞ_CỬA" và không thể convert nó sang boolean, dẫn đến lỗi Type Mismatch (sai kiểu dữ liệu). Thêm vào đó, đặc thù của HTML checkbox là nếu không được tick, nó sẽ không gửi key đó về server.
*/
