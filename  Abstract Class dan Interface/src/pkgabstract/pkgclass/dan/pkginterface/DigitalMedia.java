package pkgabstract.pkgclass.dan.pkginterface;

public class DigitalMedia extends LibraryItem implements Borrowable {

    private String fileSize;
    private String format;
    private boolean isBorrowed = false;

    public DigitalMedia(String title, int year, String fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + ")");
        System.out.println("Ukuran File: " + fileSize);
        System.out.println("Format: " + format);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (isBorrowed) {
            System.out.println("Digital media ini sedang dipinjam.");
        } else {
            isBorrowed = true;
            System.out.println("Digital media \"" + title + "\" berhasil dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (!isBorrowed) {
            System.out.println("Digital media ini tidak sedang dipinjam.");
        } else {
            isBorrowed = false;
            System.out.println("Digital media \"" + title + "\" berhasil dikembalikan.");
        }
    }
}
