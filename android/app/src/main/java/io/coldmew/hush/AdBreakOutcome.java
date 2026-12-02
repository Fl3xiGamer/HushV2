package io.coldmew.hush;

// Records the outcome of an observed break. A mute request may be followed by a successful
// restart when the network returns, and a failed restart may be followed by a mute request.
final class AdBreakOutcome {
    private String resumedIn;
    private String muteReason;
    private String skipFailure;

    void musicResumed(String elapsed) { resumedIn = elapsed; }
    void muteRequested(String reason) { muteReason = reason; }
    void skipFailed(String reason) { skipFailure = reason; }

    String result(String endReason) {
        if (resumedIn != null) return "Ad break: music resumed after restart (" + resumedIn + ")";
        if (muteReason != null) {
            return "Ad break: mute requested (" + muteReason + ")"
                    + (skipFailure == null ? "" : ". Skip failed: " + skipFailure);
        }
        if (skipFailure != null) return "Ad break: skip failed (" + skipFailure + ")";
        return "Ad break: no skip or mute (" + endReason + ")";
    }
}
