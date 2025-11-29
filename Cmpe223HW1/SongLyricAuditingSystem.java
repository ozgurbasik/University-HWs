import java.util.ArrayList;
import java.util.List;

public class SongLyricAuditingSystem {
    public List<SongLyric> songLyrics;
    public StepQueue draftingQueue;
    public StepQueue auditingQueue;
    public StepQueue finalRecordingQueue;
    public SongLyricStack crucialSongLyrics;

    /**
     * Constructor for the initialization
     */
    public SongLyricAuditingSystem() {
        songLyrics = new ArrayList<>();
        draftingQueue = new StepQueue();
        auditingQueue = new StepQueue();
        finalRecordingQueue = new StepQueue();
        crucialSongLyrics = new SongLyricStack();
    }

    /**
     * Add a new song lyric to the system and enqueue it to the "Drafting" queue
     */
    public void addSongLyric(SongLyric songLyric) {
        songLyrics.add(songLyric);
        draftingQueue.enqueue(songLyric);
    }

    /**
     * Process the next song lyric in the specified step queue
     */
    public void processNextSongLyricInQueue(String step) {
        // Determine which queue to process based on the step
        StepQueue currentQueue = null;
        if (step.equals("Drafting")) {
            currentQueue = draftingQueue;
        } else if (step.equals("Auditing")) {
            currentQueue = auditingQueue;
        } else if (step.equals("Final Recording")) {
            currentQueue = finalRecordingQueue;
        }

        // Process the next song lyric in the queue
        if (currentQueue != null && !currentQueue.isEmpty()) {
            SongLyric songLyric = (SongLyric) currentQueue.dequeue();
            System.out.println("Processing SongLyric ID: " + songLyric.getLyricID() + ", Name: " + songLyric.getName());
            moveSongLyricToNextStep(songLyric);
        } else if (!crucialSongLyrics.isEmpty() && step.equals("Drafting")) {
            // Only process crucial lyrics when checking the drafting queue and the queue is empty
            SongLyric crucialSongLyric = (SongLyric) crucialSongLyrics.pop();
            System.out.println("Processing Crucial SongLyric ID: " + crucialSongLyric.getLyricID() + ", Name: " + crucialSongLyric.getName());
            // Don't call moveSongLyricToNextStep for crucial lyrics, they're already marked as rejected
            // Just re-enqueue to drafting if needed
            if (crucialSongLyric.getCurrentStep().equals("Drafting")) {
                draftingQueue.enqueue(crucialSongLyric);
            }
        }
    }

    /**
     * Move a song lyric to the next step
     */
    public void moveSongLyricToNextStep(SongLyric songLyric) {
        String currentStep = songLyric.getCurrentStep();

        if (currentStep.equals("Drafting")) {
            // Move to Auditing if no rejections
            if (!songLyric.anyAuditorRejected()) {
                songLyric.setCurrentStep("Auditing");
                auditingQueue.enqueue(songLyric);
                System.out.println("SongLyric ID: " + songLyric.getLyricID() + " moved to Auditing step.");
            } else {
                // Handle rejection
                songLyric.updateStatus("Lyric Rejected");
                moveSongLyricToStack(songLyric);
            }
        } else if (currentStep.equals("Auditing")) {
            // Move to Final Recording if no rejections
            if (!songLyric.anyAuditorRejected()) {
                songLyric.setCurrentStep("Final Recording");
                finalRecordingQueue.enqueue(songLyric);
                System.out.println("SongLyric ID: " + songLyric.getLyricID() + " moved to Final Recording step.");
            } else {
                // Handle rejection
                songLyric.updateStatus("Lyric Rejected");
                songLyric.setCurrentStep("Drafting");
                moveSongLyricToStack(songLyric);
            }
        } else if (currentStep.equals("Final Recording")) {
            // Finalize the lyric
            songLyric.updateStatus("Lyric Finalized");
            System.out.println("SongLyric ID: " + songLyric.getLyricID() + " finalized.");
        }
    }

    /**
     * Move a song lyric to the stack for crucial treatment
     */
    public void moveSongLyricToStack(SongLyric songLyric) {
        crucialSongLyrics.push(songLyric);
        System.out.println("SongLyric ID: " + songLyric.getLyricID() + " has been moved to the stack crucially. Current Status: " + songLyric.getStatus());
    }

    /**
     * Show all crucial song lyrics in the stack
     */
    public void showStack() {
        if (!crucialSongLyrics.isEmpty()) {
            System.out.println("Crucial SongLyric ID: " + ((SongLyric)crucialSongLyrics.peek()).getLyricID() + 
                               ", Name: " + ((SongLyric)crucialSongLyrics.peek()).getName());
        } else {
            System.out.println("Stack is empty");
        }
    }

    /**
     * Show all song lyrics in a specified step's queue
     */
    public void showQueue(String step) {
        if (step.equals("Drafting")) {
            System.out.println(draftingQueue.viewQueue());
        } else if (step.equals("Auditing")) {
            System.out.println(auditingQueue.viewQueue());
        } else if (step.equals("Final Recording")) {
            System.out.println(finalRecordingQueue.viewQueue());
        }
    }

    /**
     * Get the current status of a specified song lyric by its ID
     */
    public String getSongLyricStatus(int lyricID) {
        for (SongLyric songLyric : songLyrics) {
            if (songLyric.getLyricID() == lyricID) {
                return "SongLyric ID: " + songLyric.getLyricID() + ", Status: " + songLyric.getStatus() + 
                       ", Current Step: " + songLyric.getCurrentStep() + "," + 
                       " Latest Auditing: " + songLyric.getLatestAuditing();
            }
        }
        return "Song Lyric not found";
    }

    /**
     * Show all song lyrics in the system
     */
    public void showAllSongLyrics() {
        for (SongLyric songLyric : songLyrics) {
            System.out.println("SongLyric ID: " + songLyric.getLyricID() + ", Name: " + songLyric.getName() + 
                               ", Status: " + songLyric.getStatus() + ", Current Step: " + songLyric.getCurrentStep());
        }
    }
}