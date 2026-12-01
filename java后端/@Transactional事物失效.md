# @Transactional 失效七场景：
- ①数据库不支持 
- ②类内 this 调绕过代理 
- ③private 代理拦不住 
- ④异常不匹配（默认只滚 RuntimeException，受检异常不滚，加 rollbackFor=Exception.class 才滚）
- ⑤多线程主/子互不回滚 
- ⑥传播 REQUIRED 有则加入无则新建 / REQUIRES_NEW 总是新建 / NESTED 嵌套只滚自己一段 
- ⑦类没被 Spring 管理就没代理。代理：容器给的是替身不是本人，代理先开事务再放行原方法。落点：发布文章全过程，任一步出错全部回滚。