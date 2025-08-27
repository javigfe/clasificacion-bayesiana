import controller.*;
import model.Model;

import view.SwingView;

public class App {
    public static void main(String[] args) throws Exception {
        SwingView view = new SwingView();
        Model model = new Model();
        Controller c = new Controller(model, view);
        c.mostrarMenu();
    }
}


