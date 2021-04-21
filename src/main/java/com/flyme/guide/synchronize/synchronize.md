## synchronized

> 使用方式：
* 同步不同方法，锁的是当前对象
* 同步静态方法，锁的是当前类
* 同步代码块，锁的是（）中的对象


1. 修饰同步代码块时是采用monitorenter与monitorexit指令控制 分别是获取监视器锁以及释放监视器锁
2. 修饰方法时会将此方法标志为ACC_SYNCHRONIZED 标志此方法是否为同步方法 如果是静态方法会有ACC_STATIC标识

## volatile

>使用方式

1. 只能修饰变量，可以保持可见性却不能保证原子性

* 多线程中保证变量可见性
* 防止指令重排序

初始化对象时:

`线程A中 {
    context = loadContext();
    inited = true;
}`

`线程B中 {
    if (inited)
        fun(context);
}`

如果线程A中的指令发生了重排序，那么B中很可能就会拿到一个尚未初始化或尚未初始化完成的context,从而引发程序错误。
