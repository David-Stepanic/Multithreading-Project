# Java Multithreading
 
Examples and notes from freeCodeCamp's [Multithreading for Beginners](https://www.youtube.com/watch?v=gvQGKRlgop4) course (6 h), from raw threads to `java.util.concurrent`.
 
## Course topics
 
- **Thread basics:** sequential execution, `Runnable` vs `Thread`, `join`, daemon threads, priorities
- **Synchronization:** `synchronized` methods and blocks, `wait` / `notify`, producer-consumer
- **Executors:** single, fixed, cached and scheduled pools, pool sizing, `Callable` / `Future`
- **Concurrent collections:** synchronized collections, `BlockingQueue`, `ConcurrentMap`, `CopyOnWriteArrayList`
- **Coordination:** `CountDownLatch`, `CyclicBarrier`, `Exchanger`, `Semaphore`, mutex
- **Locks:** `ReentrantLock`, `Condition`, `ReadWriteLock`
- **Correctness:** visibility and `volatile`, atomic variables, deadlocks
- **Parallelism:** `ForkJoinPool`

## Key takeaways
 
**Shared state**
- `synchronized` protects shared state; `join` waits for completion. A correct shared counter needs both.
- Use one lock per piece of shared state, not per method, and keep critical sections short.
- `volatile` guarantees visibility, not atomicity. `count++` still needs a lock or an atomic.
 
**Waiting and coordination**
- `wait` releases the lock, `sleep` does not. Always call `wait` in a loop that re-checks the condition.
- `BlockingQueue` replaces hand-written `wait` / `notify` in most producer-consumer cases.
- `CountDownLatch` is single-use, `CyclicBarrier` is reusable. A semaphore limits how many threads get in; a mutex allows only one.
 
**Executors**
- Submit tasks to a pool instead of creating threads by hand, and always shut the pool down.
- Pool size depends on the work: about one thread per core for CPU-bound tasks, more for I/O-bound ones.
- Cached pools have no thread limit and fixed pools have an unbounded queue, so both can exhaust memory under load.
 
**Locks and collections**
- `ReentrantLock` adds `tryLock`, timeouts and multiple conditions, but must be released in `finally`.
- Prevent deadlocks by always acquiring locks in the same order.
- `ConcurrentHashMap` makes single calls atomic, not sequences of calls. Use `merge` or `computeIfAbsent` for those.
- `CopyOnWriteArrayList` and `ReadWriteLock` pay off when reads far outnumber writes.
