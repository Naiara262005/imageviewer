package software.ulpgc.imageviewer.architecture.filter;

public interface Filter {
    byte[] apply(byte[] bitmap);
}