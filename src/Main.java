import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

            PharmacyCategory painkillerCategory=new PharmacyCategory(0,"painkiller");
            PharmacyCategory antibioticCategory=new PharmacyCategory(1,"antibiotics");
            PharmacyCategory supplementsCategory=new PharmacyCategory(1,"supplements");

            Pharmacy med1=new Pharmacy("Panadol",100,5,400,painkillerCategory);

            Pharmacy med2 = new Pharmacy("Amoxicillin", 201, 7.5, 80, antibioticCategory);

            Pharmacy med3 = new Pharmacy("Creatine", 301, 5.0, 100, supplementsCategory);

            ArrayList<Pharmacy> farmaka=new ArrayList<>();
            farmaka.add(med1);
            farmaka.add(med2);
            farmaka.add(med3);

            ArrayList<WarehouseMovement> movements = new ArrayList<>();

            Scanner scanner=new Scanner(System.in);

            while (true){
                System.out.println(
                        "\nΕπιλέξτε ενέργεια:\n" +
                                "1 - Προβολή όλων των φαρμάκων\n" +
                                "2 - Δημιουργία νέου φαρμάκου\n" +
                                "3 - Δημιουργία κίνησης (εισαγωγή/εξαγωγή)\n" +
                                "4 - Προβολή κινήσεων\n" +
                                "5 - Έλεγχος αποθεμάτων κάτω από όριο\n" +
                                "6 - Τερματισμός προγράμματος"

                );

                    int input=scanner.nextInt();
                    if(input>=1 && input<=6 ){

                        //Προβολή όλων των φαρμάκων
                        if(input==1){
                        System.out.println("Φάρμακα στην αποθήκη:");
                        for (Pharmacy med : farmaka) {
                            System.out.println(med);
                        }

                    }

                    // Δημιουργία νέου φαρμάκου
                    else if(input==2){
                        System.out.println("Δημιουργία νέου φαρμάκου");

                        scanner.nextLine();
                        System.out.println("Πληκτρολόγηστε ένα όνομα");
                        String name=scanner.nextLine();
                        System.out.println("Πληκτρολόγηστε id");
                        int id=scanner.nextInt();
                        System.out.println("Πληκτρολόγηστε τιμή");
                        double price=scanner.nextDouble();
                        System.out.println("Πληκτρολόγηστε απόθεμα");
                        int stock=scanner.nextInt();
                        System.out.println("Πληκτρολόγηστε τον αριθμό κατηγορίας (1-painkiller, 2-antibiotic, 3-supplements:");
                        int apantisi=scanner.nextInt();
                        if(apantisi>=1 && apantisi<=3){
                            PharmacyCategory selectedCategory;
                            if(apantisi==1){
                                selectedCategory=painkillerCategory;
                            } else if (apantisi==2) {
                                selectedCategory=antibioticCategory;
                            }else{
                                selectedCategory=supplementsCategory;
                            }
                            Pharmacy newMed = new Pharmacy(name, id, price, stock, selectedCategory);
                            farmaka.add(newMed);
                            System.out.println("To νέο φάρμακο προστέθηκε: " + newMed.getName());
                        }
                        else{
                            System.out.println("Το φάρμακο δεν δημιουργήθηκε" );
                            continue;
                        }

                    }

                    //Δημιουργία κίνησης (εισαγωγή/εξαγωγή)
                    else if(input==3){
                        System.out.println("Θέλετε να κάνουμε inport ή export?");
                        scanner.nextLine();
                        String apantisi=scanner.nextLine();

                        if(apantisi.equalsIgnoreCase("export")){
                            System.out.println("Πληκτρολόγηστε το φάρμακο");
                            String farmako=scanner.nextLine();

                            Pharmacy pharmacy=null;
                            for(Pharmacy med  : farmaka){
                                if(farmako.equalsIgnoreCase(med .getName())){
                                    pharmacy=med ;
                                    break;
                                }
                            }
                            if(pharmacy == null){
                                System.out.println("Δεν βρέθηκε φάρμακο με αυτό το όνομα.");
                                continue;
                            }

                            System.out.println("Πληκτρολόγηστε την ποσότητα");
                            int quantity=scanner.nextInt();
                            scanner.nextLine();

                            if(quantity<=pharmacy.getStock()){
                                System.out.println("Μπορεί να γίνει η εξαγωγή");
                                pharmacy.setStock(pharmacy.getStock() - quantity);
                            }

                            else{
                                System.out.println("Το απόθεμα δεν επαρκεί για την εξαγωγή");
                                continue;
                            }

                            System.out.println("Πληκτρολόγηστε και την ημερομηνία εξαγωγής");
                            String date=scanner.nextLine();

                            WarehouseMovement newmovement=new WarehouseMovement("export",pharmacy,quantity,date);
                            movements.add(newmovement);
                          }

                        else if (apantisi.equalsIgnoreCase("import")) {
                            System.out.println("Πληκτρολόγηστε το φάρμακο");
                            String farmako=scanner.nextLine();

                            Pharmacy pharmacy=null;
                            for(Pharmacy med  : farmaka){
                                if(farmako.equalsIgnoreCase(med .getName())){
                                    pharmacy=med ;
                                    break;
                                }
                            }

                            if(pharmacy == null){
                                System.out.println("Δεν βρέθηκε φάρμακο με αυτό το όνομα.");
                                continue;
                            }

                            System.out.println("Πληκτρολόγηστε την ποσότητα");
                            int quantity=scanner.nextInt();
                            pharmacy.setStock(quantity+pharmacy.getStock());
                            scanner.nextLine();

                            System.out.println("Πληκτρολόγηστε και την ημερομηνία εισαγωγής");
                            String date=scanner.nextLine();

                            WarehouseMovement newmovement=new WarehouseMovement("import",pharmacy,quantity,date);
                            movements.add(newmovement);
                        }
                        else{
                            System.out.println("Πληκτρολόγηστε import ή export");
                            continue;
                        }
                    }

                    //Προβολή κινήσεων
                    else if(input == 4){
                        if(movements.isEmpty()){
                            System.out.println("Δεν υπάρχουν καταχωρημένες κινήσεις.");
                        } else {
                            System.out.println("Διάλεξτε τις κινήσεις που θέλετε να σας δείξουμε,all,export ή inport?");
                            scanner.nextLine();
                            String apantisi=scanner.nextLine();
                            if(apantisi.equalsIgnoreCase("all")){
                                for(WarehouseMovement move : movements){
                                    System.out.println(move);
                                }
                            }
                            else if(apantisi.equalsIgnoreCase("export")){
                                for(WarehouseMovement move : movements){
                                    if(move.getMovement_type().equalsIgnoreCase("export")){
                                        System.out.println(move);
                                    }
                                }
                            }

                            else if(apantisi.equalsIgnoreCase("import")){
                                for(WarehouseMovement move : movements){
                                    if(move.getMovement_type().equalsIgnoreCase("import")){
                                        System.out.println(move);
                                    }
                                }
                            }
                            else{
                                System.out.println("Πληκτρολόγηστε μια απο τις επιλογές all,export ή inport");
                                continue;
                            }
                        }
                    }

                    //Έλεγχος αποθεμάτων κάτω από όριο
                    else if(input==5){
                        for(Pharmacy med : farmaka){
                            if(med.getStock() < 10){
                                System.out.println("Χαμηλό απόθεμα: " + med.getName() + " - " + med.getStock());
                            }
                        }
                    }

                    //Τερματισμός προγράμματος
                    else if(input==6){
                        break;
                    }
                }

                //Επιστροφή στο μενού επιλογών
                else{
                    System.out.println("Δώστε απάντηση απο το 1 εως το 6");
                    continue;
                }

            }
        }
    }
