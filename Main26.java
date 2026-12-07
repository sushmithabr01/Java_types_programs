interface MediaPlayer {
    void play();
    void pause();
    void stop();
}

class AudioPlayer implements MediaPlayer {
    private String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Audio Player: Playing audio...");
    }

    public void pause() {
        status = "Paused";
        System.out.println("Audio Player: Audio paused.");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Audio Player: Audio stopped.");
    }

    public void displayStatus() {
        System.out.println("Audio Status: " + status);
    }
}

class VideoPlayer implements MediaPlayer {
    private String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Video Player: Playing video...");
    }

    public void pause() {
        status = "Paused";
        System.out.println("Video Player: Video paused.");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Video Player: Video stopped.");
    }

    public void displayStatus() {
        System.out.println("Video Status: " + status);
    }
}

class OnlineStreamingPlayer implements MediaPlayer {
    private String status = "Stopped";
    public void play() {
        status = "Playing";
        System.out.println("Online Streaming: Streaming content...");
    }
    public void pause() {
        status = "Paused";
        System.out.println("Online Streaming: Stream paused.");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Online Streaming: Streaming stopped.");
    }

    public void displayStatus() {
        System.out.println("Streaming Status: " + status);
    }
}

public class Main26 {
    public static void main(String[] args) {

        MediaPlayer audio = new AudioPlayer();
        MediaPlayer video = new VideoPlayer();
        MediaPlayer online = new OnlineStreamingPlayer();

        System.out.println("--- Audio Player ---");
        audio.play();
        audio.pause();
        audio.stop();
        ((AudioPlayer) audio).displayStatus();

        System.out.println("\n--- Video Player ---");
        video.play();
        video.pause();
        video.stop();
        ((VideoPlayer) video).displayStatus();

        System.out.println("\n--- Online Streaming Player ---");
        online.play();
        online.pause();
        online.stop();
        ((OnlineStreamingPlayer) online).displayStatus();
    }
}

