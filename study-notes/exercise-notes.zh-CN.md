# CSC207 练习笔记

## 读 UML 时，先找箭头指向谁

看[车辆类图](../plantuml/exercises/vehicles-uml-starter.puml)。从 `ElectricCar` 沿实线空心三角走，会到 `Car`。沿虚线空心三角走，会到 `Chargeable`。翻成 Java 就是 `class ElectricCar extends Car implements Chargeable`。

写下 `Vehicle v = new ElectricCar("Demo");` 之后，能直接调用 `v.charge()` 吗？不能。编译器根据变量声明的类型 `Vehicle` 查找方法，而它没有声明 `charge()`。同一个对象用 `Chargeable` 类型的变量引用时就可以调用。换成 `v.maxSpeed()` 则可以编译，因为 `Vehicle` 声明了这个方法，运行时才决定执行 `ElectricCar` 的实现。

## 用一次预约检验图书馆模型

在[图书馆类图](../plantuml/exercises/library-uml-starter.puml)里，两位读者先后预约同一本已借出的书，系统怎么知道下一位是谁？只给书加一个 `boolean hasHold` 会丢掉读者身份和顺序。因此每笔 `Hold` 都关联一位读者，每本可借的书保留一个有序队列。

“现在是否已借出”可以由书关联的当前借阅记录回答。另一种设计是向中央借阅登记表查询。前者能就地检查预约条件，后者便于统一查找逾期记录。如果两处都独立保存“已借出”状态，还书时漏更新一处就会产生矛盾。这就是题目要求比较的取舍。[场景步骤和自习室用例](../exercises/design-answers.md)

## 用同一个目的地理解 Strategy

在[导航练习](../exercises/ex16-strategy/src/main/java/Navigator.java)里，给同一个 `Navigator` 和同一个目的地 `Library`，先传入 `DrivingDirections`，再通过 `setDirectionGenerator` 换成 `TransitDirections`。第一次得到 `Drive to Library`，第二次得到 `Take transit to Library`。如果两次都返回开车路线，就该检查 setter 是否更新了策略，以及 `getDirections` 是否调用了当前策略。

[Manager 练习](../exercises/ex15-dependency-inversion/src/main/java/Manager.java)关注另一个问题：高层代码依赖哪一种类型？字段声明为 `IWorker` 只解决了一半。如果 setter 收到 `SuperWorker` 后仍自己 `new Worker()`，传进来的实现就永远不会被调用。由调用方提供实现，`Manager` 通过接口调用 `work()`，才完成这道题的依赖倒置。

## 用一个边界值检查哈希计算

在[哈希练习](../exercises/ex06-overloading/src/main/java/MyHashing.java)里，旧 seed 取 `Integer.MAX_VALUE`，新字符取 `'A'`（数值 65）。数学上的和是 2,147,483,712，除以 42 的余数是 24。若先用 `int` 相加，和会溢出，随后取余得到 -22。先把旧 seed 提升为 `long` 再相加，才能保住中间值。

还有一个容易漏掉的断言：紧接着调用整数重载 `hash(0)`，它应该返回 65。这样既验证了刚才的余数，也验证了对象已把新字符存成 seed。[可运行的回归检查](../verification/HashBoundaryChecks.java)
