package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Photo implements Printable {
    private String filename;

    public Photo(String filename) {
        this.filename = filename;
    }

    @Override
    public void print() {
        System.out.println("Печать фотографии: " + filename);
    }
}

