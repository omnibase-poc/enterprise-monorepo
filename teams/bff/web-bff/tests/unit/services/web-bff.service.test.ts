import { Uweb-bffService } from '../../../src/services/web-bff.service';

describe('Uweb-bffService', () => {
  let service: Uweb-bffService;

  beforeEach(() => {
    service = new Uweb-bffService();
  });

  it('should create a web-bff', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const result = await service.create(data);
    expect(result.name).toBe(data.name);
    expect(result.id).toBeDefined();
  });

  it('should find all web-bffs', async () => {
    const result = await service.findAll();
    expect(Array.isArray(result)).toBe(true);
  });
});
