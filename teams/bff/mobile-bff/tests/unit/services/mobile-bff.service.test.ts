import { Umobile-bffService } from '../../../src/services/mobile-bff.service';

describe('Umobile-bffService', () => {
  let service: Umobile-bffService;

  beforeEach(() => {
    service = new Umobile-bffService();
  });

  it('should create a mobile-bff', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const result = await service.create(data);
    expect(result.name).toBe(data.name);
    expect(result.id).toBeDefined();
  });

  it('should find all mobile-bffs', async () => {
    const result = await service.findAll();
    expect(Array.isArray(result)).toBe(true);
  });
});
