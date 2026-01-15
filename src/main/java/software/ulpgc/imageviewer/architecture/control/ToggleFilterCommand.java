package software.ulpgc.imageviewer.architecture.control;

import software.ulpgc.imageviewer.architecture.filter.Filter;

public class ToggleFilterCommand implements Command {
    private final ImagePresenter presenter;
    private final Filter filter;

    public ToggleFilterCommand(ImagePresenter presenter, Filter filter) {
        this.presenter = presenter;
        this.filter = filter;
    }

    @Override
    public void execute() {
        presenter.toggleFilter(filter);
    }
}