## synchronized

> 使用方式：
* 同步不同方法，锁的是当前对象
* 同步静态方法，锁的是当前类
* 同步代码块，锁的是（）中的对象


. 修饰同步代码块时是采用monitorenter与monitorexit指令控制 分别是获取监视器锁以及释放监视器锁
. 修饰方法时会将此方法标志为ACC_SYNCHRONIZED 标志此方法是否为同步方法 如果是静态方法会有ACC_STATIC标识
