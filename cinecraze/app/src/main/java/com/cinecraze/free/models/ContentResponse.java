package com.cinecraze.free.models;

import java.util.List;

public class ContentResponse {
    private Pagination pagination;
    private List<Category> categories;

    public Pagination getPagination() {
        return pagination;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public static class Pagination {
        private int total_items;
        private int page;
        private int limit;
        private int total_pages;

        public int getTotal_items() {
            return total_items;
        }

        public int getPage() {
            return page;
        }

        public int getLimit() {
            return limit;
        }

        public int getTotal_pages() {
            return total_pages;
        }
    }
}
