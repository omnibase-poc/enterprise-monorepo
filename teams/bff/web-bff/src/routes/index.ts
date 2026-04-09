import { Router } from 'express';
import web-bffRoutes from './web-bff.routes';

const router = Router();

router.use('/web-bffs', web-bffRoutes);

export default router;
