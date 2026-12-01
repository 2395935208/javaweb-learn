# @Valid：
参数校验，标在 Controller 方法参数上、@RequestBody 前面；

JSON → 转对象 → 校验 → 通过才进方法体，失败抛 MethodArgumentNotValidException、全局处理回 400。

注解：@NotNull 只拦 null、@NotBlank 还拦空和纯空格、@Size 管长度、@Min/@Max 管数值范围。

落点：seckill 注册/登录的 RegisterRequest / LoginRequest。