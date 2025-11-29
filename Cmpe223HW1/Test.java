

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        SongLyricAuditingSystem system = new SongLyricAuditingSystem();
        
        try {
            Scanner scanner = new Scanner(new File("sample_input.txt"));
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ", 2);
                String command = parts[0];
                
                if (command.equals("ADD_SONGLYRIC")) {
                    // Fix: Handle the quoted string properly
                    int firstQuote = parts[1].indexOf('"');
                    int lastQuote = parts[1].lastIndexOf('"');
                    
                    if (firstQuote != -1 && lastQuote != -1) {
                        String beforeQuote = parts[1].substring(0, firstQuote).trim();
                        int lyricID = Integer.parseInt(beforeQuote);
                        String name = parts[1].substring(firstQuote + 1, lastQuote);
                        String afterQuote = parts[1].substring(lastQuote + 1).trim();
                        boolean formalAuditingFlag = Boolean.parseBoolean(afterQuote);
                        
                        SongLyric songLyric = new SongLyric(lyricID, name, formalAuditingFlag);
                        system.addSongLyric(songLyric);
                    } else {
                        // Fallback to original parsing if quotes aren't found
                        String[] params = parts[1].split(" ", 3);
                        int lyricID = Integer.parseInt(params[0]);
                        String name = params[1].replace("\"", "");
                        boolean formalAuditingFlag = Boolean.parseBoolean(params[2]);
                        SongLyric songLyric = new SongLyric(lyricID, name, formalAuditingFlag);
                        system.addSongLyric(songLyric);
                    }
                } else if (command.equals("ADD_AUDITOR")) {
                    // Fix: Handle the quoted string properly
                    int firstQuote = parts[1].indexOf('"');
                    int lastQuote = parts[1].lastIndexOf('"');
                    
                    if (firstQuote != -1 && lastQuote != -1) {
                        String beforeQuote = parts[1].substring(0, firstQuote).trim();
                        int lyricID = Integer.parseInt(beforeQuote);
                        String auditor = parts[1].substring(firstQuote + 1, lastQuote);
                        
                        for (int i = 0; i < system.songLyrics.size(); i++) {
                            if (system.songLyrics.get(i).getLyricID() == lyricID) {
                                system.songLyrics.get(i).addAuditor(auditor);
                                break;
                            }
                        }
                    } else {
                        // Fallback to original parsing
                        String[] params = parts[1].split(" ", 2);
                        int lyricID = Integer.parseInt(params[0]);
                        String auditor = params[1].replace("\"", "");
                        
                        for (int i = 0; i < system.songLyrics.size(); i++) {
                            if (system.songLyrics.get(i).getLyricID() == lyricID) {
                                system.songLyrics.get(i).addAuditor(auditor);
                                break;
                            }
                        }
                    }
                } else if (command.equals("CHECK_STATUS")) {
                    int lyricID = Integer.parseInt(parts[1]);
                    System.out.println(system.getSongLyricStatus(lyricID));
                } else if (command.equals("PROCESS_QUEUE")) {
                    String step = parts[1];
                    system.processNextSongLyricInQueue(step);
                } else if (command.equals("ADD_AUDITING")) {
                    // Fix: Handle the quoted string properly
                    int firstQuote = parts[1].indexOf('"');
                    int lastQuote = parts[1].lastIndexOf('"');
                    
                    if (firstQuote != -1 && lastQuote != -1) {
                        String beforeQuote = parts[1].substring(0, firstQuote).trim();
                        int lyricID = Integer.parseInt(beforeQuote);
                        String auditing = parts[1].substring(firstQuote + 1, lastQuote);
                        
                        for (int i = 0; i < system.songLyrics.size(); i++) {
                            if (system.songLyrics.get(i).getLyricID() == lyricID) {
                                system.songLyrics.get(i).addAuditing(auditing.split(":")[0].trim(), auditing);
                                break;
                            }
                        }
                    } else {
                        // Fallback to original parsing
                        String[] params = parts[1].split(" ", 2);
                        int lyricID = Integer.parseInt(params[0]);
                        String auditing = params[1].replace("\"", "");
                        
                        for (int i = 0; i < system.songLyrics.size(); i++) {
                            if (system.songLyrics.get(i).getLyricID() == lyricID) {
                                system.songLyrics.get(i).addAuditing(auditing.split(":")[0].trim(), auditing);
                                break;
                            }
                        }
                    }
                } else if (command.equals("MOVE_TO_NEXT_STEP")) {
                    int lyricID = Integer.parseInt(parts[1]);
                    
                    for (int i = 0; i < system.songLyrics.size(); i++) {
                        if (system.songLyrics.get(i).getLyricID() == lyricID) {
                            system.moveSongLyricToNextStep(system.songLyrics.get(i));
                            break;
                        }
                    }
                } else if (command.equals("MOVE_TO_STACK")) {
                    int lyricID = Integer.parseInt(parts[1]);
                    
                    for (int i = 0; i < system.songLyrics.size(); i++) {
                        if (system.songLyrics.get(i).getLyricID() == lyricID) {
                            system.moveSongLyricToStack(system.songLyrics.get(i));
                            break;
                        }
                    }
                } else if (command.equals("SHOW_STACK")) {
                    system.showStack();
                } else if (command.equals("SHOW_QUEUE")) {
                    String step = parts[1];
                    system.showQueue(step);
                } else if (command.equals("SHOW_ALL_SONGLYRICS")) {
                    system.showAllSongLyrics();
                }
            }
            
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}