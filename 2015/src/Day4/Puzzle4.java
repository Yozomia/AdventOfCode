import util.Day;
import util.FileManager;
import util.Filename;

import javax.xml.bind.DatatypeConverter;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException, NoSuchAlgorithmException {
    MessageDigest md = MessageDigest.getInstance("MD5");
    String line = "abcdef";
    for (Byte currentByte : line.getBytes()){
        System.out.println(currentByte.toString());
    }

    md.update(line.getBytes());
    byte[] digest = md.digest();
    String myHash = DatatypeConverter.printHexBinary(digest).toUpperCase();
    System.out.println(myHash);
    //String md5Hex = DigestUtils.md5Hex().toUpperCase();
    //part1test();
    //part1();
}

private void part1test() throws IOException {
    System.out.println("******* PART 2 TEST *******");
    FileManager fm = new FileManager(Day.DAY4, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        //System.out.println(line + " = " + calculateNumberOfHouseVisited(line, 2));
    }
}

private void part1() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY4, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int totalNbHouse = 0;
    while ((line = br.readLine()) != null) {
        //int nbHouse = calculateNumberOfHouseVisited(line, 1);
        //totalNbHouse += nbHouse;
    }
    System.out.println("totalNbHouse = " + totalNbHouse);
}

//private void part2test() throws IOException {
//    System.out.println("******* PART 2 TEST *******");
//    FileManager fm = new FileManager(Day.DAY3, Filename.INPUTTEST);
//    BufferedReader br = fm.getBufferedReader();
//    String line;
//    int noLine = 1;
//    while ((line = br.readLine()) != null) {
//        System.out.println(line + " = " + calculateNumberOfHouseVisited(line, 2));
//    }
//}