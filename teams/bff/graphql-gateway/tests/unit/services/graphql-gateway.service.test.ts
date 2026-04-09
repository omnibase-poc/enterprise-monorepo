import { Ugraphql-gatewayService } from '../../../src/services/graphql-gateway.service';

describe('Ugraphql-gatewayService', () => {
  let service: Ugraphql-gatewayService;

  beforeEach(() => {
    service = new Ugraphql-gatewayService();
  });

  it('should create a graphql-gateway', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const result = await service.create(data);
    expect(result.name).toBe(data.name);
    expect(result.id).toBeDefined();
  });

  it('should find all graphql-gateways', async () => {
    const result = await service.findAll();
    expect(Array.isArray(result)).toBe(true);
  });
});
