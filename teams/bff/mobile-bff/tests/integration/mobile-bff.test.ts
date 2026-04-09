import request from 'supertest';
import app from '../../src/index';

describe('Umobile-bff API', () => {
  it('should get all mobile-bffs', async () => {
    const response = await request(app).get('/api/v1/mobile-bffs');
    expect(response.status).toBe(200);
    expect(Array.isArray(response.body)).toBe(true);
  });

  it('should create a mobile-bff', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const response = await request(app)
      .post('/api/v1/mobile-bffs')
      .send(data);
    expect(response.status).toBe(201);
    expect(response.body.name).toBe(data.name);
  });
});
