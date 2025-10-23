# 好代码的标准
1. 正确
2. 易读
3. 可扩展性
4. 速度

## 命名
- 变量：名词，第一个字母小写，每个词首字母大写
- 方法：动词，第一个字母小写，如getSize(), drawWithColor()
- 类：名词，第一个字母大写，如Shape, WebPage

## 好的类设计
- 默认fields和methods都是private
- 只有需要public的时候才public
- 用一个method来获取field

## 调试
1. 避免错误：
- 代码复用
- 先思考整体布局
- 多练习

2. 发现错误：
- 测试潜在的错误
- 检查所有的可能（如何编写事例）

3. 修复警告

# 为什么使用methods？
- 实现代码复用，避免重复
- 不需要理解即可使用

# 为什么使用objects？
- 包含一系列变量和方法
- 使界面更简洁，使用方便

# Interface
implements
- 方法的集合（只有方法）
- 没代码，只有定义（signatures）

# 继承
extends
- 只能从一个class继承
- class A extends B {}
- A有B所有的属性和方法
- A可以替换B的方法 by reimplementing

# Exceptions 例外
1. NullPointerException
2. ArrayIndexOutOfBoundsException
3. ClassCastException
4. RuntimeException 


## Exception是一个class，可以直接继承
public class MyException extends Exception {

}

public Object get(int index) throws ArrayOutOfBoundsException {
    If (index < 0 || index >= size())
        throw new
    ArrayOutOfBoundsException(“”+index);
}

## 使用get处理Exception
1. try catch
try {
    get(-1);
} cathch (ArrayOutOfBoundsException err) {
    System.out.prinIn("oh dear!");
}

2. rethrow
void doBad() throws ArrayOutOfBoundsException {
    get(-1);
}

# I/O
- InputStream 是数据流，1byte就是一个数字，InputStream stream = System.in;
- InputStreamReader 是一个class，但是只能一个字母一个字母
   new InputStreamReader(stream)
- BufferedReader 缓存一串数字
    new BufferReader(new InputStreamReader(System.in));
    String readLine()
- FileReader 读取文件
    FileReader fr = new FileReader("readme.txt");

