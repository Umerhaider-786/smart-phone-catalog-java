package com.umer.spring;

//This class depends on a Products object (dependency)
public class PhoneCatalog {
	private Products products;

	// Constructor Dependency Injection:
    // Spring will inject an object of type Products
    public PhoneCatalog(Products products) {
        this.products = products;
    }

    // Calls the method of injected dependency
    public void showCatalog() {
        products.printMessage();
    }
}
