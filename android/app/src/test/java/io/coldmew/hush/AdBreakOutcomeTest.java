package io.coldmew.hush;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AdBreakOutcomeTest {
    @Test public void successfulRestartSupersedesOfflineMute() {
        AdBreakOutcome outcome = new AdBreakOutcome();
        outcome.muteRequested("offline");
        outcome.musicResumed("2.0 s");
        assertEquals("Ad break: music resumed after restart (2.0 s)", outcome.result(""));
    }

    @Test public void muteFallbackRetainsTheSkipFailure() {
        AdBreakOutcome outcome = new AdBreakOutcome();
        outcome.skipFailed("the ad came back");
        outcome.muteRequested("restart cooldown");
        assertEquals("Ad break: mute requested (restart cooldown). Skip failed: the ad came back",
                outcome.result("playback continued"));
    }

    @Test public void closedSessionRetainsTheSkipFailure() {
        AdBreakOutcome outcome = new AdBreakOutcome();
        outcome.skipFailed("Spotify did not start");
        assertEquals("Ad break: skip failed (Spotify did not start)", outcome.result("Spotify closed"));
    }

    @Test public void unhandledBreakRecordsTheEndReason() {
        assertEquals("Ad break: no skip or mute (Spotify closed)", new AdBreakOutcome().result("Spotify closed"));
    }
}
