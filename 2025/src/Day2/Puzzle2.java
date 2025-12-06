import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws URISyntaxException {
    long invalidIdTotal = 0;
    FileManager fm = new FileManager(Day.DAY2, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    try {
        String line;
        while ((line = br.readLine()) != null) {
            String[] idListArray = line.split(",");
            for (String idRange : idListArray) {
               String[] idArray =  idRange.split("-");
               System.out.println("idRange: " + idRange);
               for (long i = Long.parseLong(idArray[0]); i <= Long.parseLong(idArray[1]); i++){
                   if (isNotValidId(i)) {
                       System.out.println("id: " + i +  " is not valid");
                       invalidIdTotal += i;
                   } else {
                       System.out.println("id: " + i +  " is valid");
                   }
               }
            }
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("invalidIdTotal: " + invalidIdTotal);
}

private boolean isNotValidId(long id){
    String myStringID = String.valueOf(id);
    for (int i = 2; i <= myStringID.length(); i++) {
        if (isNotValidId(myStringID, i)){
            return true;
        }
    }
    return false;
}

private boolean isNotValidId(String myStringID, int nbTimes){
    if (myStringID.length() % nbTimes > 0)
        return false;
    else {
        int nbCharToValidate = myStringID.length() / nbTimes;
        System.out.println("nbCharToValidate = " + nbCharToValidate);
        String oldPart = myStringID.substring(0, nbCharToValidate);
        System.out.println("oldPart = " + oldPart);
        for (int position = nbCharToValidate ; position < myStringID.length() ; position += nbCharToValidate){
            String newPart = myStringID.substring(position, position + nbCharToValidate);
            System.out.println("newPart = " + newPart);
            if (!oldPart.equals(newPart)){
                return false;
            }
        }
        return true;
    }
}
