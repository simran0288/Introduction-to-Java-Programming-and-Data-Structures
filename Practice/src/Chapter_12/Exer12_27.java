package Chapter_12;

import java.io.File;

public class Exer12_27 {
    public static void main(String[] args) {
        if (args.length != 1){
            System.out.println("Invalid arguments.");
            System.exit(0);
        }
        String fileName = args[0]; //"/Users/akashvirk/IdeaProjects/demo/Practice/src/Chapter_13";
        File file = new File(fileName);
        if (!file.exists() || !file.isDirectory()){
            System.out.println("Invalid directory name");
            System.exit(1);
        }
        String[] files = file.list();
        if ( files == null || files.length == 0 ){
            System.out.println("No files in the directory");
            System.exit(2);
        }
        for (String exer: files){
            if (exer.startsWith("Exercise")){
                String left = exer.substring(8);
                String[] nums = left.split("_");

                if (nums[0].length() == 1){
                    nums[0] = "0"+nums[0];
                }
                if (nums[1].length() == 1){
                    nums[1] = "0"+nums[1];
                }
                String newName = "Exercise"+nums[0]+"_"+nums[1];

                File oldFile = new File(file, exer);
                File newFile = new File(file, newName);

                // Rename the file
                boolean renamed = oldFile.renameTo(newFile);

                // Check if the renaming was successful
                if (renamed) {
                    System.out.println("Renamed: " + exer + " -> " + newName);
                } else {
                    System.out.println("Failed to rename: " + exer);
                }

            }
        }
    }
}
