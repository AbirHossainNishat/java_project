// SoundAdapter.java

interface SoundPlayer {
    void playSound();
}

class OldSoundSystem {
    public void playAudio() {
        System.out.println("🔊 Playing battle sound...");
    }
}

public class SoundAdapter implements SoundPlayer {

    private OldSoundSystem oldSound;

    public SoundAdapter() {
        oldSound = new OldSoundSystem();
    }

    @Override
    public void playSound() {
        oldSound.playAudio();
    }
}