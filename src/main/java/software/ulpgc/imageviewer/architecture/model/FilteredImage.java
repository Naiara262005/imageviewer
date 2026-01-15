package software.ulpgc.imageviewer.architecture.model;

import software.ulpgc.imageviewer.architecture.filter.Filter;

public class FilteredImage implements Image {
    private final Image image;
    private final Filter filter;

    // Cachés (Lazy Loading)
    private byte[] bitmap;
    private Image next;
    private Image prev;

    public FilteredImage(Image image, Filter filter) {
        this.image = image;
        this.filter = filter;
    }

    @Override
    public String id() {
        return image.id();
    }

    @Override
    public byte[] bitmap() {
        if (bitmap == null) bitmap = filter.apply(image.bitmap());
        return bitmap;
    }

    @Override
    public Image next() {
        if (next == null) next = new FilteredImage(image.next(), filter);
        return next;
    }

    @Override
    public Image previous() {
        if (prev == null) prev = new FilteredImage(image.previous(), filter);
        return prev;
    }

    public Image original() {
        return image;
    }
}