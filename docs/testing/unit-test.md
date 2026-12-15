# 单元测试

- ServiceImpl 纯逻辑: Mock Mapper
- Feign 客户端: WireMock
- SnowflakeIdGenerator: 确定性测试
- BizException: 参数边界

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {
    @Mock OrdersMapper mapper;
    @InjectMocks OrderServiceImpl orderService;

    @Test void createBeautyOrder_success() { ... }
}