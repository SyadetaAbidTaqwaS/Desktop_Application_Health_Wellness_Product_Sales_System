package com.gstock.models;

import com.gstock.repository.AuthenticationRepository;
import com.gstock.views.ViewsFactory;

public class Model {
    private final ViewsFactory viewsFactory;
    private final AuthenticationRepository authFactory;
    private static Model model;

    private Model() {
        this.authFactory = new AuthenticationRepository();
        this.viewsFactory = new ViewsFactory();
    }

    public static synchronized Model getInstance() {
        if (model == null) {
            model = new Model();
        }
        return model;
    }

    public ViewsFactory getViewsFactory() {
        return viewsFactory;
    }

    public AuthenticationRepository getAuthFactory() {
        return authFactory;
    }
}
