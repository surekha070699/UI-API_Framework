package org.example.pages;

public enum Pages {
    FLIPKART_HOME("/");

    private final String path;

    Pages(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}

