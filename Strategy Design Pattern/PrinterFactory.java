public class PrinterFactory {
    public static IPrint createPrinter(PrintType printType) {
        IPrint chosenPrinter = null;
        if (printType == PrintType.VERTICAL) {
            chosenPrinter = new VerticalPrint();
        } else if (printType == PrintType.HORIZONTAL) {
            chosenPrinter = new HorizontalPrint();
        }
        return chosenPrinter;
    }
}