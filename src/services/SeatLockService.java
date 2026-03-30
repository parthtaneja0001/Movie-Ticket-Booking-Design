package services;

import enums.SeatStatus;
import models.ShowSeat;
import models.User;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// SRP: only handles seat locking/unlocking for concurrency control
public class SeatLockService {
    private final Map<ShowSeat, LockInfo> lockedSeats = new ConcurrentHashMap<>();
    private final Duration lockDuration;

    public SeatLockService(Duration lockDuration) {
        this.lockDuration = lockDuration;
    }

    public synchronized boolean lockSeats(List<ShowSeat> seats, User user) {
        // first check all seats are available
        for (ShowSeat seat : seats) {
            if (seat.getStatus() != SeatStatus.AVAILABLE && !isLockExpired(seat)) {
                return false;
            }
        }
        // lock all
        LocalDateTime expiry = LocalDateTime.now().plus(lockDuration);
        for (ShowSeat seat : seats) {
            seat.setStatus(SeatStatus.LOCKED);
            lockedSeats.put(seat, new LockInfo(user, expiry));
        }
        return true;
    }

    public void unlockSeats(List<ShowSeat> seats) {
        for (ShowSeat seat : seats) {
            seat.setStatus(SeatStatus.AVAILABLE);
            lockedSeats.remove(seat);
        }
    }

    public boolean validateLock(ShowSeat seat, User user) {
        LockInfo info = lockedSeats.get(seat);
        if (info == null) return false;
        if (LocalDateTime.now().isAfter(info.expiry)) {
            unlockSeats(List.of(seat));
            return false;
        }
        return info.user.getUserId().equals(user.getUserId());
    }

    public void releaseExpiredLocks() {
        List<ShowSeat> expired = new ArrayList<>();
        lockedSeats.forEach((seat, info) -> {
            if (LocalDateTime.now().isAfter(info.expiry)) {
                expired.add(seat);
            }
        });
        unlockSeats(expired);
    }

    private boolean isLockExpired(ShowSeat seat) {
        LockInfo info = lockedSeats.get(seat);
        return info != null && LocalDateTime.now().isAfter(info.expiry);
    }

    private static class LockInfo {
        final User user;
        final LocalDateTime expiry;
        LockInfo(User user, LocalDateTime expiry) {
            this.user = user;
            this.expiry = expiry;
        }
    }
}
