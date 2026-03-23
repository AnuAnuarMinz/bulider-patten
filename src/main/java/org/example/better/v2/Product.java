package org.example.better.v2;

import java.util.List;

public class Product {
    private String name;
    private String desc;
    private int price;
    private String brand;
    private String category;
    private int discount;
    private String createdAt;
    private String updatedAt;
    private List<String> images;


    private Product(Builder b){
        if(b.getPrice() > 0){
            this.price=b.getPrice();
        }
        this.name=b.getName();
        this.desc=b.getDesc();
        this.brand=b.getBrand();
        this.category=b.getCategory();
        this.discount=b.getDiscount();
        this.createdAt=b.getCreatedAt();
        this.updatedAt=b.getUpdatedAt();
        this.images=b.getImages();
    }

    public static Builder getBuilder(){
        return  new Builder();
    }
    public static class Builder {
        private String name;
        private String desc;
        private int price;
        private String brand;
        private String category;
        private int discount;
        private String createdAt;
        private String updatedAt;
        private List<String> images;


        Builder(){
        }

        public Product  build(){
            return new Product(this);
        }

        public String getName() {
            return name;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public String getDesc() {
            return desc;
        }

        public Builder setDesc(String desc) {
            this.desc = desc;
            return this;
        }

        public int getPrice() {
            return price;
        }

        public Builder setPrice(int price) {
            this.price = price;
            return this;
        }

        public String getBrand() {
            return brand;
        }

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public String getCategory() {
            return category;
        }

        public Builder setCategory(String category) {
            this.category = category;
            return this;
        }

        public int getDiscount() {
            return discount;
        }

        public Builder setDiscount(int discount) {
            this.discount = discount;
            return this;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public Builder setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public String getUpdatedAt() {
            return updatedAt;
        }

        public Builder setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public List<String> getImages() {
            return images;
        }

        public Builder setImages(List<String> images) {
            this.images = images;
            return this;
        }
    }

}
