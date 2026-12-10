
package com.cinebook.bookingservice.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class SeatLockService {

    private final StringRedisTemplate redisTemplate;

    private static final Duration LOCK_DURATION =
            Duration.ofMinutes(10);

    public SeatLockService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean lockSeat(Long showId, Long seatId, Long userId) {

        String key = "seat-lock:" + showId + ":" + seatId;

        Boolean locked = redisTemplate.opsForValue()
                .setIfAbsent(key, userId.toString(), LOCK_DURATION);

        return Boolean.TRUE.equals(locked);
    }

    public boolean isSeatLocked(Long showId, Long seatId) {

        String key = "seat-lock:" + showId + ":" + seatId;

        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    public String getLockOwner(Long showId, Long seatId) {

        String key = "seat-lock:" + showId + ":" + seatId;

        return redisTemplate.opsForValue().get(key);
    }


    public boolean unlockSeat(Long showId, Long seatId, Long userId) {

        String key = "seat-lock:" + showId + ":" + seatId;

        String luaScript =
                "if redis.call('get', KEYS[1]) == ARGV[1] " +
                        "then return redis.call('del', KEYS[1]) " +
                        "else return 0 end";

        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setScriptText(luaScript);
        script.setResultType(Long.class);

        Long result = redisTemplate.execute(
                script,
                List.of(key),
                userId.toString()
        );

        return Long.valueOf(1).equals(result);
    }

    public boolean isSeatLockedByUser(
            Long showId, Long seatId, Long userId) {

        String key = "seat-lock:" + showId + ":" + seatId;

        String lockOwner = redisTemplate.opsForValue().get(key);

        return userId.toString().equals(lockOwner);
    }

}
