package ViewModel;

import Model.IModel;

public class MyViewModel {
    private final IModel model;

    public MyViewModel(IModel model) {
        this.model = model;
    }

    public void generateMaze(int rows, int cols) {
        model.generateMaze(rows, cols);
    }
}
